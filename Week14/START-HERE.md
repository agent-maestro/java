# Fleet API • Week 14
The original course guide in WEEK13.md describes Week 13. Use this guide for the cloud lab. Keep the evidence folder outside the source repository. This is a restricted lab API with no user authentication. Use synthetic data only.

## 1. Local checkpoint
Extract to a new folder. Open the pom.xml in IntelliJ, choose JDK 21 for project and Maven runner, reload Maven and run clean then verify. In the folder containing pom.xml run the following in PowerShell.

```powershell
java -jar .\target\fleet-api-0.0.1-SNAPSHOT.jar
```

In another tab run `curl.exe http://localhost:8080/fleet/summary`. Expect 4 and 360. Stop with Ctrl+C. Export is absent until FLEET_BUCKET is set. Use GitHub only if course distribution rules allow it. Keep the repository private and give the grader access. Check staged files for secrets and exclude screenshots and credentials.

## 2. AWS setup in Ohio
Create a general purpose bucket with a unique lowercase name in us-east-2. Keep Block Public Access on, ACLs disabled and default SSE-S3 encryption. Create the CloudWatch log group /skillspire/fleet with a short retention period covering grading. Use an EC2 service role with the policy in ops/permissions.json after substituting the bucket name and account number. Attach via EC2 → Instances → fleet-api → Actions → Security → Modify IAM role. Check for an existing role before making changes. If the new AWS experience restricts role management, check the course's provided role or ask the TA before changing plans. Avoid long-lived keys.

Start the existing instance only when ready. Check SSH and TCP 8080 are limited to your current public IPv4 /32. Use the new public IPv4 in PowerShell. Leave 80 and 443 closed because no web server listens there.

```powershell
$ip = Read-Host 'Current EC2 public IPv4'
$key = "$HOME\.ssh\fleet-key.pem"
scp -i $key .\target\fleet-api-0.0.1-SNAPSHOT.jar "ec2-user@${ip}:/home/ec2-user/week14.jar"
scp -i $key .\ops\agent.json .\ops\measure.py "ec2-user@${ip}:/home/ec2-user/"
ssh -i $key -R 127.0.0.1:9411:127.0.0.1:9411 ec2-user@$ip
```

## 3. Logs and traces
For Zipkin, start Docker Desktop on Windows and run the following in a local terminal before the export demo. The SSH reverse tunnel above keeps the collector off the public internet. No additional inbound rule is needed.

```powershell
docker run --rm --name fleet-zipkin -p 127.0.0.1:9411:9411 openzipkin/zipkin
```

On EC2 in the SSH session, use the following commands. The agent configuration assumes this is the dedicated course instance with no existing agent configuration. Check status and look for the log stream after requests.

```bash
cd /home/ec2-user
mkdir -p logs
touch logs/fleet.log
sudo dnf install -y amazon-cloudwatch-agent
sudo /opt/aws/amazon-cloudwatch-agent/bin/amazon-cloudwatch-agent-ctl -a fetch-config -m ec2 -c file:/home/ec2-user/agent.json -s
sudo /opt/aws/amazon-cloudwatch-agent/bin/amazon-cloudwatch-agent-ctl -a status
read -p 'Private bucket name: ' FLEET_BUCKET
export FLEET_BUCKET
export FLEET_TRACE=true
java -Xmx320m -jar week14.jar
```

In the original local PowerShell tab with $ip available (or set $ip again in a new tab) run

```powershell
curl.exe -i "http://${ip}:8080/vehicles/T-301"
curl.exe -i "http://${ip}:8080/vehicles"
curl.exe -i "http://${ip}:8080/fleet/summary"
curl.exe -i -X POST "http://${ip}:8080/fleet/export"
```

Open the returned reports/ key in S3 and download the object. Check both totals. In http://localhost:9411 search recent traces for fleet-api. Expand the export request and capture the controller, service and fleet.s3.put spans with durations. The S3 span measures the client call. Capture evidence before stopping the temporary collector.

## 4. Investigation and monitoring
After a successful export, use a reversible test on the lab instance. Stop Java with Ctrl+C. Restart with `java -Xmx320m -jar week14.jar --fleet.bucket=` to override the configured bucket with a blank value. POST once. For this exercise use only CloudWatch Logs Insights to diagnose the issue. Run ops/queries.txt separately, including the ID from the error response. Inspect the actual cause. Compare the failed request with adjacent successful exports. If the cause is ambiguous, document uncertainty and gather additional log evidence before attributing it. Restart without the override, repeat the request and capture the success event. Save query results with the time range and region visible.

Create a CloudWatch dashboard named FleetAPI with an EC2 CPUUtilization line for your instance and a Logs Insights widget using query 2. Create an alarm on the same CPU metric using Average, 5 minutes, greater than 80, 2 of 2 periods, missing data treated as missing. Capture configuration and state. Record whether notifications are actually configured. A production action would page on-call via SNS to compare latency, request volume and CPU before scaling.

## 5. Repeat the performance test on EC2
Use a fresh Java process for each run. The script adds 1,000 synthetic rows to in-memory H2. Stop the demo app. Keep the tunnel tab open. Run the first command in one SSH session and the second in another session on the same EC2 machine.

```bash
FLEET_TRACE=false java -Xmx300m -jar week14.jar --fleet.baseline=true
# In the other SSH session after the seeder finishes
python3 measure.py before
```

Stop the first Java process. Repeat using --fleet.baseline=false and python3 measure.py after. Save the CSVs and console results. Restart normally to restore four vehicles. Repeat in reverse order to check for noise. Report actual values even if the improvement differs from the local test.

## 6. Recording and cleanup
Record 5–10 minutes showing the live instance, three endpoints, S3 upload and object, CloudWatch queries and dashboard, alarm, trace, measurements and investigation. Hide credentials and personal data. Verify the grader can open the video and repo links. Stop the app, exit SSH and stop EC2 after recording. Confirm Stopped. Stop Zipkin. After submission and any required retention, remove lab-only objects, bucket, dashboard, alarm and logs when no longer needed. Stopped disks still use storage. Keep the EC2 instance for later classes unless released by the instructor.
