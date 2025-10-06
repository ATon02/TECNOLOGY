package co.com.backend.reactive.api.helper;

public enum ConstHandler {

    Id_PARAM("id",null),
    IDs_PARAM("ids","")
    ;

    private final String parameterName;
    private final String defaultValue;

    ConstHandler(String parameterName, String defaultValue) {
        this.parameterName = parameterName;
        this.defaultValue = defaultValue;
    }

    public String getParameterName() {return parameterName;}

    public String getDefaultValue(){return defaultValue;}
}
