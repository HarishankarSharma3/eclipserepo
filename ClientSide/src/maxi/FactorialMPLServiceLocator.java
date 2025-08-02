/**
 * FactorialMPLServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package maxi;

public class FactorialMPLServiceLocator extends org.apache.axis.client.Service implements maxi.FactorialMPLService {

    public FactorialMPLServiceLocator() {
    }


    public FactorialMPLServiceLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public FactorialMPLServiceLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for FactorialMPL
    private java.lang.String FactorialMPL_address = "http://localhost:8804/ServerSide/services/FactorialMPL";

    public java.lang.String getFactorialMPLAddress() {
        return FactorialMPL_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String FactorialMPLWSDDServiceName = "FactorialMPL";

    public java.lang.String getFactorialMPLWSDDServiceName() {
        return FactorialMPLWSDDServiceName;
    }

    public void setFactorialMPLWSDDServiceName(java.lang.String name) {
        FactorialMPLWSDDServiceName = name;
    }

    public maxi.FactorialMPL getFactorialMPL() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(FactorialMPL_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getFactorialMPL(endpoint);
    }

    public maxi.FactorialMPL getFactorialMPL(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            maxi.FactorialMPLSoapBindingStub _stub = new maxi.FactorialMPLSoapBindingStub(portAddress, this);
            _stub.setPortName(getFactorialMPLWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setFactorialMPLEndpointAddress(java.lang.String address) {
        FactorialMPL_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (maxi.FactorialMPL.class.isAssignableFrom(serviceEndpointInterface)) {
                maxi.FactorialMPLSoapBindingStub _stub = new maxi.FactorialMPLSoapBindingStub(new java.net.URL(FactorialMPL_address), this);
                _stub.setPortName(getFactorialMPLWSDDServiceName());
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
        if ("FactorialMPL".equals(inputPortName)) {
            return getFactorialMPL();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://maxi", "FactorialMPLService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://maxi", "FactorialMPL"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("FactorialMPL".equals(portName)) {
            setFactorialMPLEndpointAddress(address);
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
