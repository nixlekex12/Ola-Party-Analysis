package com.yy.hiyo.channel.module.recommend.v3.bean;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    @NotNull
    private final List<String> a;

    private a() {
        this.a = new ArrayList();
    }

    @NotNull
    public final List<String> a() {
        return this.a;
    }
}
