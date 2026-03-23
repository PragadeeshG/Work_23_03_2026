package com.test1;

public class RebuiltSSLIndicators {
	private String sslExtension;
	private String firstBundle;
	private String sslScript;
	private String nodeIndicator;
	private String browserIndicator;
	private String simultaneousPlatform;
	private String downStreamName;
	private Integer counts;
	private String trackingID;
	private String serviceVersion;
	private String entityState;

	public RebuiltSSLIndicators() {

	}

	public RebuiltSSLIndicators(String sslExtension, String firstBundle, String sslScript, String nodeIndicator,
			String browserIndicator, String simultaneousPlatform, String downStreamName, Integer counts,
			String trackingID, String serviceVersion, String entityState) {
		super();
		this.sslExtension = sslExtension;
		this.firstBundle = firstBundle;
		this.sslScript = sslScript;
		this.nodeIndicator = nodeIndicator;
		this.browserIndicator = browserIndicator;
		this.simultaneousPlatform = simultaneousPlatform;
		this.downStreamName = downStreamName;
		this.counts = counts;
		this.trackingID = trackingID;
		this.serviceVersion = serviceVersion;
		this.entityState = entityState;
	}

	public String getSslExtension() {
		return sslExtension;
	}

	public void setSslExtension(String sslExtension) {
		this.sslExtension = sslExtension;
	}

	public String getFirstBundle() {
		return firstBundle;
	}

	public void setFirstBundle(String firstBundle) {
		this.firstBundle = firstBundle;
	}

	public String getSslScript() {
		return sslScript;
	}

	public void setSslScript(String sslScript) {
		this.sslScript = sslScript;
	}

	public String getNodeIndicator() {
		return nodeIndicator;
	}

	public void setNodeIndicator(String nodeIndicator) {
		this.nodeIndicator = nodeIndicator;
	}

	public String getBrowserIndicator() {
		return browserIndicator;
	}

	public void setBrowserIndicator(String browserIndicator) {
		this.browserIndicator = browserIndicator;
	}

	public String getSimultaneousPlatform() {
		return simultaneousPlatform;
	}

	public void setSimultaneousPlatform(String simultaneousPlatform) {
		this.simultaneousPlatform = simultaneousPlatform;
	}

	public String getDownStreamName() {
		return downStreamName;
	}

	public void setDownStreamName(String downStreamName) {
		this.downStreamName = downStreamName;
	}

	public Integer getCounts() {
		return counts;
	}

	public void setCounts(Integer counts) {
		this.counts = counts;
	}

	public String getTrackingID() {
		return trackingID;
	}

	public void setTrackingID(String trackingID) {
		this.trackingID = trackingID;
	}

	public String getServiceVersion() {
		return serviceVersion;
	}

	public void setServiceVersion(String serviceVersion) {
		this.serviceVersion = serviceVersion;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
