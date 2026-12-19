package com.duowan.hiyo.dress.innner.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class SubMallTab extends com.yy.base.event.kvo.e implements g {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String idKey;

    @KvoFieldAnnotation(name = "isAll")
    private boolean isAll;

    @KvoFieldAnnotation(name = "items")
    @NotNull
    private List<? extends MallBaseItem> items;

    @NotNull
    private final c key;

    @KvoFieldAnnotation(name = "name")
    @NotNull
    private String name;

    @Nullable
    private TopMallTab topTab;
    private final long version;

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

    public SubMallTab(@NotNull c r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        this.key = r2;
        this.version = r3;
        this.name = "";
        this.items = r.m();
        this.idKey = "";
    }

    public /* synthetic */ SubMallTab(c r1, long r2, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = 0;
    L5:
        this(r1, r2);
    }

    @NotNull
    public final List<MallBaseItem> getItems() {
        return this.items;
    }

    @Override // com.duowan.hiyo.dress.innner.service.g
    @NotNull
    public c getKey() {
        return this.key;
    }

    @Override // com.duowan.hiyo.dress.innner.service.g
    @NotNull
    public String getName() {
        return this.name;
    }

    @Nullable
    public final TopMallTab getTopTab() {
        return this.topTab;
    }

    public final long getVersion() {
        return this.version;
    }

    @NotNull
    public final String idKey() {
        if (Intrinsics.c(this.idKey, "") == false) goto L10;
        StringBuilder r0 = new StringBuilder();
        TopMallTab r1 = this.topTab;
        if (r1 == null) goto L7;
        c r2 = r1.getKey();
    L8:
        r0.append(r2);
        r0.append('_');
        r0.append(getKey());
        this.idKey = r0.toString();
        goto L10
    L7:
        r2 = null;
    L10:
        return this.idKey;
    }

    public final boolean isAll() {
        return this.isAll;
    }

    public final void setAll(boolean r1) {
        this.isAll = r1;
    }

    public final void setItems(@NotNull List<? extends MallBaseItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("items", r2);
    }

    public void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.name = r2;
    }

    public final void setTopTab(@Nullable TopMallTab r1) {
        this.topTab = r1;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("SubMallTab(name='");
        r0.append(getName());
        r0.append("', id=");
        r0.append(getKey());
        r0.append(", version=");
        r0.append(this.version);
        r0.append(", items = ");
        List<? extends MallBaseItem> r1 = this.items;
        ArrayList r2 = new ArrayList(r.w(r1, 10));
        Iterator<T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.add(((MallBaseItem) r3.next()).getKey());
        goto L4
    L6:
        r0.append(r2);
        r0.append(')');
        return r0.toString();
    }
}
