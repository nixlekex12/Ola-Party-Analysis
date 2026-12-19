package com.duowan.hiyo.virtualmall.resource;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class VirtualMallResourceData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final Map<Long, CommodityLabel> labels;

    @KvoFieldAnnotation(name = "kvo_res_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<CommodityItem> resourceList;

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

    public VirtualMallResourceData() {
        this.resourceList = new com.yy.base.event.kvo.list.a(this, "kvo_res_list");
        this.labels = new LinkedHashMap();
    }

    @NotNull
    public final Map<Long, CommodityLabel> getLabels() {
        return this.labels;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<CommodityItem> getResourceList() {
        return this.resourceList;
    }
}
