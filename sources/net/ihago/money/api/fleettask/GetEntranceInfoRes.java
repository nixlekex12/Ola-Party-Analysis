package net.ihago.money.api.fleettask;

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
public final class GetEntranceInfoRes extends AndroidMessage<GetEntranceInfoRes, Builder> {
    public static final ProtoAdapter<GetEntranceInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEntranceInfoRes> CREATOR = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_LEFT_TEXT = "";
    public static final String DEFAULT_RIGHT_TEXT = "";
    public static final Long DEFAULT_SEQUENCE = null;
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.fleettask.EntranceInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<EntranceInfo> acts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String left_text;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String right_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer status;

    public static final class Builder extends Message.Builder<GetEntranceInfoRes, Builder> {
        public List<EntranceInfo> acts;
        public String jump_url;
        public String left_text;
        public Result result;
        public String right_text;
        public long sequence;
        public int status;

        public Builder() {
            this.acts = Internal.newMutableList();
        }

        public Builder acts(List<EntranceInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.acts = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntranceInfoRes build() {
            return new GetEntranceInfoRes(this.result, Long.valueOf(this.sequence), this.acts, Integer.valueOf(this.status), this.left_text, this.right_text, this.jump_url, super.buildUnknownFields());
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder left_text(String r1) {
            this.left_text = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder right_text(String r1) {
            this.right_text = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntranceInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetEntranceInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_STATUS = 0;
    }

    public GetEntranceInfoRes(Result r10, Long r11, List<EntranceInfo> r12, Integer r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetEntranceInfoRes(Result r2, Long r3, List<EntranceInfo> r4, Integer r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.sequence = r3;
        this.acts = Internal.immutableCopyOf("acts", r4);
        this.status = r5;
        this.left_text = r6;
        this.right_text = r7;
        this.jump_url = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntranceInfoRes) == true) goto L8;
        return false;
    L8:
        GetEntranceInfoRes r6 = (GetEntranceInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L25;
        if (this.acts.equals(r6.acts) == false) goto L25;
        if (Internal.equals(this.status, r6.status) == false) goto L25;
        if (Internal.equals(this.left_text, r6.left_text) == false) goto L25;
        if (Internal.equals(this.right_text, r6.right_text) == false) goto L25;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L25;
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
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.acts.hashCode()) * 37;
        Integer r9 = this.status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.left_text;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.right_text;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.jump_url;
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
        r0.sequence = this.sequence.longValue();
        r0.acts = Internal.copyOf(this.acts);
        r0.status = this.status.intValue();
        r0.left_text = this.left_text;
        r0.right_text = this.right_text;
        r0.jump_url = this.jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
