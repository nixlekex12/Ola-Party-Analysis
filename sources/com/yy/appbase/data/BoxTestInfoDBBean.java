package com.yy.appbase.data;

import com.google.gson.annotations.SerializedName;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.Transient;
import io.objectbox.annotation.Uid;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class BoxTestInfoDBBean implements b {
    String avatar;
    String birthday;
    String city;
    String country;
    String extend;
    String extendMap;
    int height;

    @Id
    long id;

    @Transient
    boolean isLiked;

    @SerializedName("account_type")
    @Uid
    String mAccountType;

    @SerializedName("bind_account")
    @Uid
    String mBindAccount;

    @Transient
    long mBlockTime;

    @SerializedName("last_login_location")
    @Uid
    String mLastLoginLocation;

    @SerializedName("sex_mutable")
    @Uid
    int mSexMutable;
    String nick;
    String province;
    int relationship;
    int sex;
    String sign;

    @Index
    long uid;
    int weight;
    long zodiac;

    public BoxTestInfoDBBean() {
    }

    public long a() {
        return this.uid;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return Long.valueOf(a());
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }
}
