package net.ihago.channel.srv.follow;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFollowListReq extends AndroidMessage<GetFollowListReq, Builder> {
    public static final ProtoAdapter<GetFollowListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetFollowListReq> CREATOR = null;
    public static final Long DEFAULT_CURSOR = null;
    public static final Long DEFAULT_UID = null;
    public static final Boolean DEFAULT_WITH_CINFO = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long cursor;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 14)
    public final CInfo selector;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean with_cinfo;

    public static final class Builder extends Message.Builder<GetFollowListReq, Builder> {
        public long cursor;
        public Page page;
        public CInfo selector;
        public long uid;
        public boolean with_cinfo;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFollowListReq build() {
            return new GetFollowListReq(this.page, Long.valueOf(this.uid), Long.valueOf(this.cursor), Boolean.valueOf(this.with_cinfo), this.selector, super.buildUnknownFields());
        }

        public Builder cursor(Long r3) {
            this.cursor = r3.longValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder selector(CInfo r1) {
            this.selector = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder with_cinfo(Boolean r1) {
            this.with_cinfo = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetFollowListReq> r0 = ProtoAdapter.newMessageAdapter(GetFollowListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_CURSOR = 0L;
        DEFAULT_WITH_CINFO = Boolean.FALSE;
    }

    public GetFollowListReq(Page r8, Long r9, Long r10, Boolean r11, CInfo r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetFollowListReq(Page r2, Long r3, Long r4, Boolean r5, CInfo r6, ByteString r7) {
        super(ADAPTER, r7);
        this.page = r2;
        this.uid = r3;
        this.cursor = r4;
        this.with_cinfo = r5;
        this.selector = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFollowListReq) == true) goto L8;
        return false;
    L8:
        GetFollowListReq r6 = (GetFollowListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.cursor, r6.cursor) == false) goto L21;
        if (Internal.equals(this.with_cinfo, r6.with_cinfo) == false) goto L21;
        if (Internal.equals(this.selector, r6.selector) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.cursor;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.with_cinfo;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        CInfo r15 = this.selector;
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
        r0.page = this.page;
        r0.uid = this.uid.longValue();
        r0.cursor = this.cursor.longValue();
        r0.with_cinfo = this.with_cinfo.booleanValue();
        r0.selector = this.selector;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
