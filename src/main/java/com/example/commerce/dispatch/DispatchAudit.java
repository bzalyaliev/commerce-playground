package com.example.commerce.dispatch;

public interface DispatchAudit {

    void manifestCreated(String manifestId, int parcelCount);
}
