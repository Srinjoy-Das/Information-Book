package com.srinjoy.informationbook;

public class ModelClass {

    private String imageName;
    private String CatagoryName;

    public ModelClass(String imageName, String catagoryName) {
        this.imageName = imageName;
        CatagoryName = catagoryName;
    }

    public String getImageName() {
        return imageName;
    }

    public String getCatagoryName() {
        return CatagoryName;
    }
}
