package net.skillspire.fleet.aspect;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RequestLogTest {
    @Test void preservesDownstreamStatus() throws Exception {
        var response = new MockHttpServletResponse();
        new RequestLog().doFilter(new MockHttpServletRequest("GET", "/vehicles/missing"),
            response, (req, res) -> response.setStatus(404));
        assertEquals(404, response.getStatus());
    }
}
