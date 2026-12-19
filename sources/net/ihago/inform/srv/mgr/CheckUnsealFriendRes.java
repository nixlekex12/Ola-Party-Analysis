package net.ihago.inform.srv.mgr;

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
public final class CheckUnsealFriendRes extends AndroidMessage<CheckUnsealFriendRes, Builder> {
    public static final ProtoAdapter<CheckUnsealFriendRes> ADAPTER = null;
    public static final Parcelable.Creator<CheckUnsealFriendRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_BAN = null;
    public static final String DEFAULT_NOT_UNSEAL_MSG = "";
    public static final Long DEFAULT_VIO_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_ban;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String not_unseal_msg;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.inform.srv.mgr.UnsealMsg#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<UnsealMsg> unseal_msg;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 20)
    public final UserInfo user_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long vio_times;

    public static final class Builder extends Message.Builder<CheckUnsealFriendRes, Builder> {
        public boolean is_ban;
        public String not_unseal_msg;
        public Result result;
        public List<UnsealMsg> unseal_msg;
        public UserInfo user_info;
        public long vio_times;

        public Builder() {
            this.unseal_msg = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckUnsealFriendRes build() {
            return new CheckUnsealFriendRes(this.result, Boolean.valueOf(this.is_ban), this.unseal_msg, this.not_unseal_msg, Long.valueOf(this.vio_times), this.user_info, super.buildUnknownFields());
        }

        public Builder is_ban(Boolean r1) {
            this.is_ban = r1.booleanValue();
            return this;
        }

        public Builder not_unseal_msg(String r1) {
            this.not_unseal_msg = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder unseal_msg(List<UnsealMsg> r1) {
            Internal.checkElementsNotNull(r1);
            this.unseal_msg = r1;
            return this;
        }

        public Builder user_info(UserInfo r1) {
            this.user_info = r1;
            return this;
        }

        public Builder vio_times(Long r3) {
            this.vio_times = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CheckUnsealFriendRes> r0 = ProtoAdapter.newMessageAdapter(CheckUnsealFriendRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_BAN = Boolean.FALSE;
        DEFAULT_VIO_TIMES = 0L;
    }

    public CheckUnsealFriendRes(Result r9, Boolean r10, List<UnsealMsg> r11, String r12, Long r13, UserInfo r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public CheckUnsealFriendRes(Result r2, Boolean r3, List<UnsealMsg> r4, String r5, Long r6, UserInfo r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.is_ban = r3;
        this.unseal_msg = Internal.immutableCopyOf("unseal_msg", r4);
        this.not_unseal_msg = r5;
        this.vio_times = r6;
        this.user_info = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckUnsealFriendRes) == true) goto L8;
        return false;
    L8:
        CheckUnsealFriendRes r6 = (CheckUnsealFriendRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.is_ban, r6.is_ban) == false) goto L23;
        if (this.unseal_msg.equals(r6.unseal_msg) == false) goto L23;
        if (Internal.equals(this.not_unseal_msg, r6.not_unseal_msg) == false) goto L23;
        if (Internal.equals(this.vio_times, r6.vio_times) == false) goto L23;
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_ban;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.unseal_msg.hashCode()) * 37;
        String r9 = this.not_unseal_msg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.vio_times;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        UserInfo r15 = this.user_info;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.is_ban = this.is_ban.booleanValue();
        r0.unseal_msg = Internal.copyOf(this.unseal_msg);
        r0.not_unseal_msg = this.not_unseal_msg;
        r0.vio_times = this.vio_times.longValue();
        r0.user_info = this.user_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
