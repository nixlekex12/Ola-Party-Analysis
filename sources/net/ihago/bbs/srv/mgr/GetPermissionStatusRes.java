package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetPermissionStatusRes extends AndroidMessage<GetPermissionStatusRes, Builder> {
    public static final ProtoAdapter<GetPermissionStatusRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPermissionStatusRes> CREATOR = null;
    public static final Integer DEFAULT_CREATE_TAG = null;
    public static final Boolean DEFAULT_OPERATION = null;
    public static final String DEFAULT_POLICY = "";
    public static final Integer DEFAULT_POST = null;
    public static final Integer DEFAULT_REPLY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer create_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 30)
    public final Boolean operation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String policy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer post;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer reply;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPermissionStatusRes, Builder> {
        public int create_tag;
        public boolean operation;
        public String policy;
        public int post;
        public int reply;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPermissionStatusRes build() {
            return new GetPermissionStatusRes(this.result, Integer.valueOf(this.post), Integer.valueOf(this.reply), Integer.valueOf(this.create_tag), this.policy, Boolean.valueOf(this.operation), super.buildUnknownFields());
        }

        public Builder create_tag(Integer r1) {
            this.create_tag = r1.intValue();
            return this;
        }

        public Builder operation(Boolean r1) {
            this.operation = r1.booleanValue();
            return this;
        }

        public Builder policy(String r1) {
            this.policy = r1;
            return this;
        }

        public Builder post(Integer r1) {
            this.post = r1.intValue();
            return this;
        }

        public Builder reply(Integer r1) {
            this.reply = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPermissionStatusRes> r0 = ProtoAdapter.newMessageAdapter(GetPermissionStatusRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_POST = 0;
        DEFAULT_REPLY = 0;
        DEFAULT_CREATE_TAG = 0;
        DEFAULT_OPERATION = Boolean.FALSE;
    }

    public GetPermissionStatusRes(Result r9, Integer r10, Integer r11, Integer r12, String r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetPermissionStatusRes(Result r2, Integer r3, Integer r4, Integer r5, String r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.post = r3;
        this.reply = r4;
        this.create_tag = r5;
        this.policy = r6;
        this.operation = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPermissionStatusRes) == true) goto L8;
        return false;
    L8:
        GetPermissionStatusRes r6 = (GetPermissionStatusRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.post, r6.post) == false) goto L23;
        if (Internal.equals(this.reply, r6.reply) == false) goto L23;
        if (Internal.equals(this.create_tag, r6.create_tag) == false) goto L23;
        if (Internal.equals(this.policy, r6.policy) == false) goto L23;
        if (Internal.equals(this.operation, r6.operation) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.post;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.reply;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.create_tag;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.policy;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.operation;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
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
        r0.post = this.post.intValue();
        r0.reply = this.reply.intValue();
        r0.create_tag = this.create_tag.intValue();
        r0.policy = this.policy;
        r0.operation = this.operation.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
