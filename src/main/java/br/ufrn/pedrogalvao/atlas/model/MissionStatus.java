package br.ufrn.pedrogalvao.atlas.model;

public enum MissionStatus {
	PLANNED("status-planned"),
    ACTIVE("status-active"),
    SAFE_MODE("status-safe"),
    COMPLETED("status-completed"),
    ABORTED("status-aborted");

    private final String cssClass;

    MissionStatus(String cssClass) {
        this.cssClass = cssClass;
    }

    public String getCssClass() {
        return cssClass;
    }
}
