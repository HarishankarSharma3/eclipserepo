package maxi;

public class StateDataProxy implements maxi.StateData {
  private String _endpoint = null;
  private maxi.StateData stateData = null;
  
  public StateDataProxy() {
    _initStateDataProxy();
  }
  
  public StateDataProxy(String endpoint) {
    _endpoint = endpoint;
    _initStateDataProxy();
  }
  
  private void _initStateDataProxy() {
    try {
      stateData = (new maxi.StateDataServiceLocator()).getStateData();
      if (stateData != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)stateData)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)stateData)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (stateData != null)
      ((javax.xml.rpc.Stub)stateData)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public maxi.StateData getStateData() {
    if (stateData == null)
      _initStateDataProxy();
    return stateData;
  }
  
  public java.lang.String getStateDataByXml() throws java.rmi.RemoteException{
    if (stateData == null)
      _initStateDataProxy();
    return stateData.getStateDataByXml();
  }
  
  public java.lang.String allIndiaData(java.lang.String xml) throws java.rmi.RemoteException{
    if (stateData == null)
      _initStateDataProxy();
    return stateData.allIndiaData(xml);
  }
  
  
}