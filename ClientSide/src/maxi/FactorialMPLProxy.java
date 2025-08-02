package maxi;

public class FactorialMPLProxy implements maxi.FactorialMPL {
  private String _endpoint = null;
  private maxi.FactorialMPL factorialMPL = null;
  
  public FactorialMPLProxy() {
    _initFactorialMPLProxy();
  }
  
  public FactorialMPLProxy(String endpoint) {
    _endpoint = endpoint;
    _initFactorialMPLProxy();
  }
  
  private void _initFactorialMPLProxy() {
    try {
      factorialMPL = (new maxi.FactorialMPLServiceLocator()).getFactorialMPL();
      if (factorialMPL != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)factorialMPL)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)factorialMPL)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (factorialMPL != null)
      ((javax.xml.rpc.Stub)factorialMPL)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public maxi.FactorialMPL getFactorialMPL() {
    if (factorialMPL == null)
      _initFactorialMPLProxy();
    return factorialMPL;
  }
  
  public java.lang.String getFactorial(int n) throws java.rmi.RemoteException{
    if (factorialMPL == null)
      _initFactorialMPLProxy();
    return factorialMPL.getFactorial(n);
  }
  
  
}