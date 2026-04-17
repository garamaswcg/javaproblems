package com.cg.local.test.algorithms;

import java.util.List;

public class Parents {

    private int parentId;

    private String parentName;

    public int getParentId() {
        return parentId;
    }

    public void setParentId(int parentId) {
        this.parentId = parentId;
    }

    public String getParentName() {
        return parentName;
    }

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }

    private List<Children> childList;

    public List<Children> getChildList() {
        return childList;
    }

    public void setChildList(List<Children> childList) {
        this.childList = childList;
    }

    public Parents(int parentId, String parentName, List<Children> childList) {
        this.parentId = parentId;
        this.parentName = parentName;
        this.childList = childList;
    }
}
