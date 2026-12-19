package com.yy.appbase.data.relation;

import com.yy.appbase.data.b;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public final class BlacklistInfo extends e implements b {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "blacked")
    private boolean blacked;

    @Id
    @JvmField
    public long id;

    @KvoFieldAnnotation(name = "timestamp")
    private long timestamp;

    @Index
    private long uid;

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

    public BlacklistInfo() {
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return com.yy.appbase.data.a.a(this);
    }

    public final boolean getBlacked() {
        return this.blacked;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    @NotNull
    public Object getIndex() {
        return Long.valueOf(this.uid);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return com.yy.appbase.data.a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return com.yy.appbase.data.a.c(this);
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setBlacked(boolean r2) {
        setValue("blacked", Boolean.valueOf(r2));
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public final void setTimestamp(long r1) {
        setValue("timestamp", Long.valueOf(r1));
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
