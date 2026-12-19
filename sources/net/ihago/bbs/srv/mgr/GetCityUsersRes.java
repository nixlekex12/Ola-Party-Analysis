package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetCityUsersRes extends AndroidMessage<GetCityUsersRes, Builder> {
    public static final ProtoAdapter<GetCityUsersRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCityUsersRes> CREATOR = null;
    public static final String DEFAULT_CITY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String city;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.CityUser#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<CityUser> city_users;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetCityUsersRes, Builder> {
        public String city;
        public List<CityUser> city_users;
        public Page page;
        public Result result;

        public Builder() {
            this.city_users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCityUsersRes build() {
            return new GetCityUsersRes(this.result, this.page, this.city_users, this.city, super.buildUnknownFields());
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder city_users(List<CityUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.city_users = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCityUsersRes> r0 = ProtoAdapter.newMessageAdapter(GetCityUsersRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetCityUsersRes(Result r7, Page r8, List<CityUser> r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetCityUsersRes(Result r2, Page r3, List<CityUser> r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.city_users = Internal.immutableCopyOf("city_users", r4);
        this.city = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCityUsersRes) == true) goto L8;
        return false;
    L8:
        GetCityUsersRes r6 = (GetCityUsersRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (this.city_users.equals(r6.city_users) == false) goto L19;
        if (Internal.equals(this.city, r6.city) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.city_users.hashCode()) * 37;
        String r9 = this.city;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.page = this.page;
        r0.city_users = Internal.copyOf(this.city_users);
        r0.city = this.city;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
