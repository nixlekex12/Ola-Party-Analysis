package com.facebook.ads.internal.api;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Keep;
import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@UiThread
public class AdViewConstructorParams {
    public static final int CONTEXT = 0;
    public static final int CONTEXT_ATTRS = 1;
    public static final int CONTEXT_ATTRS_STYLE_ATTR = 2;
    public static final int CONTEXT_ATTRS_STYLE_ATTR_STYLE_RES = 3;
    private final AttributeSet mAttributeSet;
    private final Context mContext;
    private final int mDefStyleAttr;
    private final int mDefStyleRes;
    private final int mInitializationType;

    public AdViewConstructorParams(Context r1) {
        this.mContext = r1;
    }

    public AdViewConstructorParams(Context r2, AttributeSet r3) {
        this.mInitializationType = 1;
        this.mContext = r2;
        this.mAttributeSet = r3;
    }

    public AdViewConstructorParams(Context r2, AttributeSet r3, int r4) {
        this.mInitializationType = 2;
        this.mContext = r2;
        this.mAttributeSet = r3;
        this.mDefStyleAttr = r4;
    }

    public AdViewConstructorParams(Context r2, AttributeSet r3, int r4, int r5) {
        this.mInitializationType = 3;
        this.mContext = r2;
        this.mAttributeSet = r3;
        this.mDefStyleAttr = r4;
        this.mDefStyleRes = r5;
    }

    public AttributeSet getAttributeSet() {
        return this.mAttributeSet;
    }

    public Context getContext() {
        return this.mContext;
    }

    public int getDefStyleAttr() {
        return this.mDefStyleAttr;
    }

    public int getDefStyleRes() {
        return this.mDefStyleRes;
    }

    public int getInitializationType() {
        return this.mInitializationType;
    }
}
