package net.ihago.room.srv.follow;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetSecondaryRelationRes extends AndroidMessage<GetSecondaryRelationRes, Builder> {
    public static final ProtoAdapter<GetSecondaryRelationRes> ADAPTER = null;
    public static final Parcelable.Creator<GetSecondaryRelationRes> CREATOR = null;
    public static final String DEFAULT_TEXT = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer type;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<GetSecondaryRelationRes, Builder> {
        public Result res;
        public String text;
        public int type;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSecondaryRelationRes build() {
            return new GetSecondaryRelationRes(this.res, this.text, this.users, Integer.valueOf(this.type), super.buildUnknownFields());
        }

        public Builder res(Result r1) {
            this.res = r1;
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSecondaryRelationRes> r0 = ProtoAdapter.newMessageAdapter(GetSecondaryRelationRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
    }

    public GetSecondaryRelationRes(Result r7, String r8, List<UserInfo> r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetSecondaryRelationRes(Result r2, String r3, List<UserInfo> r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.res = r2;
        this.text = r3;
        this.users = Internal.immutableCopyOf("users", r4);
        this.type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSecondaryRelationRes) == true) goto L8;
        return false;
    L8:
        GetSecondaryRelationRes r6 = (GetSecondaryRelationRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.res, r6.res) == false) goto L19;
        if (Internal.equals(this.text, r6.text) == false) goto L19;
        if (this.users.equals(r6.users) == false) goto L19;
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.res;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.text;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.users.hashCode()) * 37;
        Integer r9 = this.type;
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
        r0.res = this.res;
        r0.text = this.text;
        r0.users = Internal.copyOf(this.users);
        r0.type = this.type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
