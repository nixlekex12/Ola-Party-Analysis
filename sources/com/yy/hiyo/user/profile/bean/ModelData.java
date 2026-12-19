package com.yy.hiyo.user.profile.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ModelData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "rawChannels")
    @NotNull
    private final List<b> rawChannels;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public ModelData() {
        this.rawChannels = new ArrayList();
    }

    @NotNull
    public final List<b> getRawChannels() {
        return this.rawChannels;
    }
}
