"""Run on the same machine as the API, using a freshly started H2 database."""
import sys, json, http.client, statistics, time, math, csv
label = sys.argv[1]
conn = http.client.HTTPConnection('127.0.0.1',8080,timeout=30)
def call(path, item=None):
    conn.request('GET' if item is None else 'POST',path,
                 None if item is None else json.dumps(item),{'Content-Type':'application/json'})
    response = conn.getresponse()
    data = response.read()
    if response.status not in (200,201):
        raise RuntimeError((response.status, data[:150]))
    return json.loads(data)
def summary():
    return call('/fleet/summary')
assert summary()==dict(vehicleCount=4,totalDailyRate=360), 'Restart the API first'
for i in range(1000):
    call('/vehicles',dict(id='BENCH-'+str(i),brand='Test',year=2020,type='Car',dailyRate=10))
times=[]
for i in range(120):
    start=time.perf_counter_ns()
    value=summary()
    elapsed=(time.perf_counter_ns()-start)/1e6
    assert value==dict(vehicleCount=1004,totalDailyRate=10360)
    if i>=20:
        times.append(elapsed)
with open(label+'.csv','w',newline='') as f:
    w=csv.writer(f)
    w.writerow(['sample','milliseconds'])
    w.writerows(enumerate(times,1))
print(label,'mean, median, p95 (ms)',*[round(v,3) for v in
      (statistics.mean(times),statistics.median(times),sorted(times)[94])])
