package com.yy.hiyo.web;

import com.yy.framework.core.m;
import com.yy.webservice.event.JsEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends com.yy.appbase.web.a {
    public a(@Nullable m r1) {
        super(r1);
    }

    @NotNull
    public JsEvent[] tO() {
        return new JsEvent[]{new com.yy.hiyo.web.js.a()};
    }
}
