package max;
import javax.ws.rs.Path;
import javax.ws.rs.POST;
import javax.ws.rs.QueryParam;

@Path("rhr")
public class RequestHandlerRest {
     //http://localhost:8804/restServerPro/ser/sum?a=3&b=4
    @POST
    @Path("sum")
    public String add(@QueryParam("a") int a, @QueryParam("b") int b) {
        int c = a + b;
        return "Add is " + c;
    }
//http://localhost:8804/restServerPro/ser/caseChange
    @POST
    @Path("caseChange")
    public String caseChange(String s) {
        return s.toUpperCase();
    }
////http://localhost:8804/restServerPro/ser/caseChange1?s="hello"
    @POST
    @Path("caseChange1")
    public String caseChange1(@QueryParam("s") String s) {
        return "Mr " + s.toUpperCase();
    }
}
