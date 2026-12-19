package net.ihago.channel.srv.edge;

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
public final class GetStartUpNoticeRes extends AndroidMessage<GetStartUpNoticeRes, Builder> {
    public static final ProtoAdapter<GetStartUpNoticeRes> ADAPTER = null;
    public static final Parcelable.Creator<GetStartUpNoticeRes> CREATOR = null;
    public static final Long DEFAULT_TOTAL_NOTICE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> avatars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> nicks;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long total_notice;

    public static final class Builder extends Message.Builder<GetStartUpNoticeRes, Builder> {
        public List<String> avatars;
        public List<String> nicks;
        public Result result;
        public long total_notice;

        public Builder() {
            this.avatars = Internal.newMutableList();
            this.nicks = Internal.newMutableList();
        }

        public Builder avatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.avatars = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetStartUpNoticeRes build() {
            return new GetStartUpNoticeRes(this.result, this.avatars, this.nicks, Long.valueOf(this.total_notice), super.buildUnknownFields());
        }

        public Builder nicks(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.nicks = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder total_notice(Long r3) {
            this.total_notice = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetStartUpNoticeRes> r0 = ProtoAdapter.newMessageAdapter(GetStartUpNoticeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL_NOTICE = 0L;
    }

    public GetStartUpNoticeRes(Result r7, List<String> r8, List<String> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetStartUpNoticeRes(Result r2, List<String> r3, List<String> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.avatars = Internal.immutableCopyOf("avatars", r3);
        this.nicks = Internal.immutableCopyOf("nicks", r4);
        this.total_notice = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetStartUpNoticeRes) == true) goto L8;
        return false;
    L8:
        GetStartUpNoticeRes r6 = (GetStartUpNoticeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.avatars.equals(r6.avatars) == false) goto L19;
        if (this.nicks.equals(r6.nicks) == false) goto L19;
        if (Internal.equals(this.total_notice, r6.total_notice) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.avatars.hashCode()) * 37) + this.nicks.hashCode()) * 37;
        Long r6 = this.total_notice;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.avatars = Internal.copyOf(this.avatars);
        r0.nicks = Internal.copyOf(this.nicks);
        r0.total_notice = this.total_notice.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
