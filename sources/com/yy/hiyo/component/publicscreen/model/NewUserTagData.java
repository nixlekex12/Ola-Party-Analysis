package com.yy.hiyo.component.publicscreen.model;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class NewUserTagData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "dataChangedFlag")
    private long dataChangedFlag;

    @KvoFieldAnnotation(name = "isMeInWhiteList")
    private boolean isMeInWhiteList;

    @KvoFieldAnnotation(name = "labels")
    @NotNull
    private final com.yy.base.event.kvo.list.a<b> labels;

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

    public NewUserTagData() {
        this.labels = new com.yy.base.event.kvo.list.a(this, "labels");
    }

    @Nullable
    public final b findLabel(long r6) {
        Iterator<b> r0 = this.labels.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        b r1 = r0.next();
        if (r1.b() != r6) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L4;
    L13:
        return r1;
    L8:
        r2 = false;
        goto L9
    L11:
        r1 = null;
        goto L13
    }

    public final long getDataChangedFlag() {
        return this.dataChangedFlag;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<b> getLabels() {
        return this.labels;
    }

    public final boolean isMeInWhiteList() {
        return this.isMeInWhiteList;
    }

    public final void setDataChangedFlag(long r1) {
        setValue("dataChangedFlag", Long.valueOf(r1));
    }

    public final void setMeInWhiteList(boolean r2) {
        setValue("isMeInWhiteList", Boolean.valueOf(r2));
    }
}
