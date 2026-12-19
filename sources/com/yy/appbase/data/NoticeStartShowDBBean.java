package com.yy.appbase.data;

import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public final class NoticeStartShowDBBean implements b {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String avatar;

    @NotNull
    private String birthday;

    @Id
    @JvmField
    public long id;

    @Index
    @JvmField
    public long mIndex;

    @NotNull
    private String nick;
    private int sex;
    private long ts;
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

    public NoticeStartShowDBBean() {
        this.nick = "";
        this.avatar = "";
        this.birthday = "";
        this.sex = 1;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return com.yy.appbase.data.a.a(this);
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getBirthday() {
        return this.birthday;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    @NotNull
    public Object getIndex() {
        return Long.valueOf(this.mIndex);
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
    public final String getNick() {
        return this.nick;
    }

    public final int getSex() {
        return this.sex;
    }

    public final long getTs() {
        return this.ts;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.avatar = r2;
    }

    public final void setBirthday(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.birthday = r2;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public final void setNick(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.nick = r2;
    }

    public final void setSex(int r1) {
        this.sex = r1;
    }

    public final void setTs(long r1) {
        this.ts = r1;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
