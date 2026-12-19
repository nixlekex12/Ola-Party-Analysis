package com.yy.appbase.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.Transient;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public final class MatchRecord extends com.yy.base.event.kvo.e implements b {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "createAt")
    private long createAt;

    @Id
    @JvmField
    public long id;

    @KvoFieldAnnotation(name = "isFree")
    private boolean isFree;

    @Transient
    private boolean isNetWork;

    @KvoFieldAnnotation(name = "isSponsorByMe")
    private boolean isSponsorByMe;

    @KvoFieldAnnotation(name = "matchType")
    private int matchType;

    @Index
    private long targetUid;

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

    public MatchRecord() {
        this.matchType = -1;
    }

    @Override // com.yy.appbase.data.b
    public boolean canDelete() {
        if (getMatchType() >= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final long getCreateAt() {
        return this.createAt;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    @NotNull
    public Object getIndex() {
        return Long.valueOf(this.targetUid);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return com.yy.appbase.data.a.b(this);
    }

    public final int getMatchType() {
        if (com.yy.base.env.a.e() == false) goto L7;
        return -1;
    L7:
        return this.matchType;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return com.yy.appbase.data.a.c(this);
    }

    public final long getTargetUid() {
        return this.targetUid;
    }

    public final boolean isFree() {
        return this.isFree;
    }

    public final boolean isMatch() {
        if (getMatchType() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isNetWork() {
        return this.isNetWork;
    }

    public final boolean isSponsorByMe() {
        return this.isSponsorByMe;
    }

    public final void setCreateAt(long r1) {
        setValue("createAt", Long.valueOf(r1));
    }

    public final void setFree(boolean r2) {
        setValue("isFree", Boolean.valueOf(r2));
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public final void setMatchType(int r2) {
        setValue("matchType", Integer.valueOf(r2));
    }

    public final void setNetWork(boolean r1) {
        this.isNetWork = r1;
    }

    public final void setSponsorByMe(boolean r2) {
        setValue("isSponsorByMe", Boolean.valueOf(r2));
    }

    public final void setTargetUid(long r1) {
        this.targetUid = r1;
    }
}
