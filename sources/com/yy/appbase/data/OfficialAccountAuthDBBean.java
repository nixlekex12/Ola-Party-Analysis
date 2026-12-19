package com.yy.appbase.data;

import com.inmobi.commons.core.configs.AdConfig;
import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.NameInDb;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public final class OfficialAccountAuthDBBean implements b {

    @Id
    @JvmField
    public long id;

    @Index
    @JvmField
    public long uid;

    @NameInDb
    private long updateTimeMills;

    public OfficialAccountAuthDBBean() {
        this(0, 0, 0, 7, null);
    }

    public OfficialAccountAuthDBBean(long r1, long r3, long r5) {
        this.id = r1;
        this.uid = r3;
        this.updateTimeMills = r5;
    }

    public /* synthetic */ OfficialAccountAuthDBBean(long r7, long r9, long r11, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 1) == 0) goto L5;
        long r2 = 0;
    L7:
        if ((r13 & 2) == 0) goto L9;
        long r4 = 0;
    L11:
        if ((r13 & 4) == 0) goto L13;
        long r12 = 0;
    L14:
        this(r2, r4, r12);
        return;
    L13:
        r12 = r11;
        goto L14
    L9:
        r4 = r9;
        goto L11
    L5:
        r2 = r7;
        goto L7
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return a.a(this);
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
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public int getMaxStoreNum() {
        return AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
    }

    public final long getUpdateTimeMills() {
        return this.updateTimeMills;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public final void setUpdateTimeMills(long r1) {
        this.updateTimeMills = r1;
    }
}
