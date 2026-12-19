package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoundInfoRes extends AndroidMessage<GetRoundInfoRes, Builder> {
    public static final ProtoAdapter<GetRoundInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoundInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_HASINTRODUCE = null;
    public static final RoundStatus DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _status_value;

    @WireField(adapter = "net.ihago.room.srv.makefriend.CPData#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<CPData> cp_values;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean hasIntroduce;

    @WireField(adapter = "net.ihago.room.srv.makefriend.FriendInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<FriendInfo> publish_friends;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result res;

    @WireField(adapter = "net.ihago.room.srv.makefriend.FriendInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<FriendInfo> select_friends;

    @WireField(adapter = "net.ihago.room.srv.makefriend.RoundStatus#ADAPTER", tag = 10)
    public final RoundStatus status;

    @WireField(adapter = "net.ihago.room.srv.makefriend.CPData#ADAPTER", tag = 3)
    public final CPData user_data;

    public static final class Builder extends Message.Builder<GetRoundInfoRes, Builder> {
        private int _status_value;
        public List<CPData> cp_values;
        public boolean hasIntroduce;
        public List<FriendInfo> publish_friends;
        public Result res;
        public List<FriendInfo> select_friends;
        public RoundStatus status;
        public CPData user_data;

        public Builder() {
            this.select_friends = Internal.newMutableList();
            this.publish_friends = Internal.newMutableList();
            this.cp_values = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoundInfoRes build() {
            return new GetRoundInfoRes(this.res, this.status, this._status_value, this.select_friends, this.publish_friends, Boolean.valueOf(this.hasIntroduce), this.cp_values, this.user_data, super.buildUnknownFields());
        }

        public Builder cp_values(List<CPData> r1) {
            Internal.checkElementsNotNull(r1);
            this.cp_values = r1;
            return this;
        }

        public Builder hasIntroduce(Boolean r1) {
            this.hasIntroduce = r1.booleanValue();
            return this;
        }

        public Builder publish_friends(List<FriendInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.publish_friends = r1;
            return this;
        }

        public Builder res(Result r1) {
            this.res = r1;
            return this;
        }

        public Builder select_friends(List<FriendInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.select_friends = r1;
            return this;
        }

        public Builder status(RoundStatus r2) {
            this.status = r2;
            if (r2 == RoundStatus.UNRECOGNIZED) goto L5;
            this._status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder user_data(CPData r1) {
            this.user_data = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoundInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetRoundInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = RoundStatus.NotStart;
        DEFAULT_HASINTRODUCE = Boolean.FALSE;
    }

    public GetRoundInfoRes(Result r11, RoundStatus r12, int r13, List<FriendInfo> r14, List<FriendInfo> r15, Boolean r16, List<CPData> r17, CPData r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetRoundInfoRes(Result r2, RoundStatus r3, int r4, List<FriendInfo> r5, List<FriendInfo> r6, Boolean r7, List<CPData> r8, CPData r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_STATUS.getValue();
        this.res = r2;
        this.status = r3;
        this._status_value = r4;
        this.select_friends = Internal.immutableCopyOf("select_friends", r5);
        this.publish_friends = Internal.immutableCopyOf("publish_friends", r6);
        this.hasIntroduce = r7;
        this.cp_values = Internal.immutableCopyOf("cp_values", r8);
        this.user_data = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoundInfoRes) == true) goto L8;
        return false;
    L8:
        GetRoundInfoRes r6 = (GetRoundInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.res, r6.res) == false) goto L27;
        if (Internal.equals(this.status, r6.status) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._status_value), Integer.valueOf(r6._status_value)) == false) goto L27;
        if (this.select_friends.equals(r6.select_friends) == false) goto L27;
        if (this.publish_friends.equals(r6.publish_friends) == false) goto L27;
        if (Internal.equals(this.hasIntroduce, r6.hasIntroduce) == false) goto L27;
        if (this.cp_values.equals(r6.cp_values) == false) goto L27;
        if (Internal.equals(this.user_data, r6.user_data) == false) goto L27;
        return true;
    }

    public final int getStatusValue() {
        return this._status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.res;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        RoundStatus r6 = this.status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((((r5 + r7) * 37) + this._status_value) * 37) + this.select_friends.hashCode()) * 37) + this.publish_friends.hashCode()) * 37;
        Boolean r9 = this.hasIntroduce;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.cp_values.hashCode()) * 37;
        CPData r12 = this.user_data;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.status = this.status;
        Builder.access$002(r0, this._status_value);
        r0.select_friends = Internal.copyOf(this.select_friends);
        r0.publish_friends = Internal.copyOf(this.publish_friends);
        r0.hasIntroduce = this.hasIntroduce.booleanValue();
        r0.cp_values = Internal.copyOf(this.cp_values);
        r0.user_data = this.user_data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
