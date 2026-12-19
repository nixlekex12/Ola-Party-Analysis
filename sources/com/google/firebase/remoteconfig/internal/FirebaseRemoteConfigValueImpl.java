package com.google.firebase.remoteconfig.internal;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigValue;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseRemoteConfigValueImpl implements FirebaseRemoteConfigValue {
    private final int source;
    private final String value;

    FirebaseRemoteConfigValueImpl(String r1, int r2) {
        this.value = r1;
        this.source = r2;
    }

    private String asTrimmedString() {
        return asString().trim();
    }

    private void throwIfNullValue() {
        if (this.value == null) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    public boolean asBoolean() throws IllegalArgumentException {
        if (this.source != 0) goto L5;
        return false;
    L5:
        String r0 = asTrimmedString();
        if (ConfigGetParameterHandler.TRUE_REGEX.matcher(r0).matches() == false) goto L9;
        return true;
    L9:
        if (ConfigGetParameterHandler.FALSE_REGEX.matcher(r0).matches() == false) goto L12;
        return false;
    L12:
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", new Object[]{r0, "boolean"}));
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    public byte[] asByteArray() {
        if (this.source != 0) goto L7;
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_BYTE_ARRAY;
    L7:
        return this.value.getBytes(ConfigGetParameterHandler.FRC_BYTE_ARRAY_ENCODING);
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    public double asDouble() {
        if (this.source != 0) goto L6;
        return 0.0d;
    L6:
        String r0 = asTrimmedString();
        return Double.valueOf(r0).doubleValue();
    L9:
        e = move-exception;
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", new Object[]{r0, "double"}), e);
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    public long asLong() {
        if (this.source != 0) goto L6;
        return 0;
    L6:
        String r0 = asTrimmedString();
        return Long.valueOf(r0).longValue();
    L9:
        e = move-exception;
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", new Object[]{r0, "long"}), e);
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    public String asString() {
        if (this.source != 0) goto L6;
        return "";
    L6:
        throwIfNullValue();
        return this.value;
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    public int getSource() {
        return this.source;
    }
}
