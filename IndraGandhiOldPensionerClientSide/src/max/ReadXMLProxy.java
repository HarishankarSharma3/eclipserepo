package max;

public class ReadXMLProxy implements max.ReadXML {
  private String _endpoint = null;
  private max.ReadXML readXML = null;
  
  public ReadXMLProxy() {
    _initReadXMLProxy();
  }
  
  public ReadXMLProxy(String endpoint) {
    _endpoint = endpoint;
    _initReadXMLProxy();
  }
  
  private void _initReadXMLProxy() {
    try {
      readXML = (new max.ReadXMLServiceLocator()).getReadXML();
      if (readXML != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)readXML)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)readXML)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (readXML != null)
      ((javax.xml.rpc.Stub)readXML)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public max.ReadXML getReadXML() {
    if (readXML == null)
      _initReadXMLProxy();
    return readXML;
  }
  
  public void getXML(java.lang.String xml) throws java.rmi.RemoteException{
    if (readXML == null)
      _initReadXMLProxy();
    readXML.getXML(xml);
  }
  
  
}