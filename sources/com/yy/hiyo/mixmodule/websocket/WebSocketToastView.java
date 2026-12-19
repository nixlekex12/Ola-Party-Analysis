package com.yy.hiyo.mixmodule.websocket;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes8.dex */
public class WebSocketToastView extends YYFrameLayout {
    public WebSocketToastView(Context r3) {
        this(r3, null, 0);
    }

    public WebSocketToastView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public WebSocketToastView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        LayoutInflater.from(r1).inflate(R.layout.layout_websocket_toast, this, true);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
