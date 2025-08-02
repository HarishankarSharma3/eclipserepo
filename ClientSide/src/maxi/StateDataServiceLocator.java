/**
 * StateDataServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package maxi;

public class StateDataServiceLocator extends org.apache.axis.client.Service implements maxi.StateDataService {

    public StateDataServiceLocator() {
    }


    public StateDataServiceLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public StateDataServiceLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for StateData
    private java.lang.String StateData_address = "http://localhost:8804/ServerSide/services/StateData";

    public java.lang.String getStateDataAddress() {
        return StateData_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String StateDataWSDDServiceName = "StateData";

    public java.lang.String getStateDataWSDDServiceName() {
        return StateDataWSDDServiceName;
    }

    public void setStateDataWSDDServiceName(java.lang.String name) {
        StateDataWSDDServiceName = name;
    }

    public maxi.StateData getStateData() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(StateData_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getStateData(endpoint);
    }

    public maxi.StateData getStateData(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            maxi.StateDataSoapBindingStub _stub = new maxi.StateDataSoapBindingStub(portAddress, this);
            _stub.setPortName(getStateDataWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setStateDataEndpointAddress(java.lang.String address) {
        StateData_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (maxi.StateData.class.isAssignableFrom(serviceEndpointInterface)) {
                maxi.StateDataSoapBindingStub _stub = new maxi.StateDataSoapBindingStub(new java.net.URL(StateData_address), this);
                _stub.setPortName(getStateDataWSDDServiceName());
                return _stub;
            }
        }
        catch (java.lang.Throwable t) {
            throw new javax.xml.rpc.ServiceException(t);
        }
        throw new javax.xml.rpc.ServiceException("There is no stub implementation for the interface:  " + (serviceEndpointInterface == null ? "null" : serviceEndpointInterface.getName()));
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(javax.xml.namespace.QName portName, Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        if (portName == null) {
            return getPort(serviceEndpointInterface);
        }
        java.lang.String inputPortName = portName.getLocalPart();
        if ("StateData".equals(inputPortName)) {
            return getStateData();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://maxi", "StateDataService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://maxi", "StateData"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("StateData".equals(portName)) {
            setStateDataEndpointAddress(address);
        }
        else 
{ // Unknown Port Name
            throw new javax.xml.rpc.ServiceException(" Cannot set Endpoint Address for Unknown Port" + portName);
        }
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(javax.xml.namespace.QName portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        setEndpointAddress(portName.getLocalPart(), address);
    }

}
