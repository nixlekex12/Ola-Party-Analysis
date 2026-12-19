package com.yy.appbase.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.Transient;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public final class FriendSymbolInfo extends com.yy.base.event.kvo.e implements b {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_has_show_permit")
    private boolean hasShowPermit;

    @Id
    @JvmField
    public long id;

    @KvoFieldAnnotation(name = "kvo_is_wearing")
    private boolean isWearing;

    @KvoFieldAnnotation(name = "kvo_level")
    private int level;

    @KvoFieldAnnotation(name = "kvo_symbol_icon")
    @NotNull
    private String symbolIcon;

    @KvoFieldAnnotation(name = "kvo_type")
    private int type;

    @Index
    private long uid;

    @Transient
    private boolean updated;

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

    public FriendSymbolInfo() {
        this.symbolIcon = "";
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return com.yy.appbase.data.a.a(this);
    }

    public final boolean getHasShowPermit() {
        return this.hasShowPermit;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    @NotNull
    public Long getIndex() {
        return Long.valueOf(this.uid);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ Object getIndex() {
        return getIndex();
    }

    public final int getLevel() {
        return this.level;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return com.yy.appbase.data.a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return com.yy.appbase.data.a.c(this);
    }

    @NotNull
    public final String getSymbolIcon() {
        return this.symbolIcon;
    }

    public final int getType() {
        return this.type;
    }

    public final long getUid() {
        return this.uid;
    }

    public final boolean getUpdated() {
        return this.updated;
    }

    public final boolean isWearing() {
        return this.isWearing;
    }

    public final void setHasShowPermit(boolean r2) {
        setValue("kvo_has_show_permit", Boolean.valueOf(r2));
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public final void setLevel(int r2) {
        setValue("kvo_level", Integer.valueOf(r2));
    }

    public final void setSymbolIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_symbol_icon", r2);
    }

    public final void setType(int r2) {
        setValue("kvo_type", Integer.valueOf(r2));
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }

    public final void setUpdated(boolean r1) {
        this.updated = r1;
    }

    public final void setWearing(boolean r2) {
        setValue("kvo_is_wearing", Boolean.valueOf(r2));
    }

    public final boolean shouldShow() {
        if (this.isWearing == true) goto L5;
    L7:
        return false;
    L5:
        if (this.hasShowPermit == false) goto L7;
        return true;
    }

    @NotNull
    public String toString() {
        return "FriendSymbolInfo(uid=" + this.uid + ", isWearing=" + this.isWearing + ", hasShowPermit=" + this.hasShowPermit + ", type=" + this.type + ", level=" + this.level + ')';
    }
}
