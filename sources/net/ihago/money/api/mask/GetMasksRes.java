package net.ihago.money.api.mask;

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
public final class GetMasksRes extends AndroidMessage<GetMasksRes, Builder> {
    public static final ProtoAdapter<GetMasksRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMasksRes> CREATOR = null;
    public static final String DEFAULT_REQUEST_VERSION = "";
    public static final Long DEFAULT_SEQUENCE = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.mask.MaskGroupInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<MaskGroupInfo> infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String request_version;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer type;

    public static final class Builder extends Message.Builder<GetMasksRes, Builder> {
        public List<MaskGroupInfo> infos;
        public String request_version;
        public Result result;
        public long sequence;
        public int type;

        public Builder() {
            this.infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMasksRes build() {
            return new GetMasksRes(this.result, Long.valueOf(this.sequence), this.request_version, Integer.valueOf(this.type), this.infos, super.buildUnknownFields());
        }

        public Builder infos(List<MaskGroupInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }

        public Builder request_version(String r1) {
            this.request_version = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetMasksRes> r0 = ProtoAdapter.newMessageAdapter(GetMasksRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_TYPE = 0;
    }

    public GetMasksRes(Result r8, Long r9, String r10, Integer r11, List<MaskGroupInfo> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetMasksRes(Result r2, Long r3, String r4, Integer r5, List<MaskGroupInfo> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.sequence = r3;
        this.request_version = r4;
        this.type = r5;
        this.infos = Internal.immutableCopyOf("infos", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMasksRes) == true) goto L8;
        return false;
    L8:
        GetMasksRes r6 = (GetMasksRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L21;
        if (Internal.equals(this.request_version, r6.request_version) == false) goto L21;
        if (Internal.equals(this.type, r6.type) == false) goto L21;
        if (this.infos.equals(r6.infos) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        int r8 = (r5 + r7) * 37;
        String r9 = this.request_version;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.type;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.infos.hashCode();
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
        r0.result = this.result;
        r0.sequence = this.sequence.longValue();
        r0.request_version = this.request_version;
        r0.type = this.type.intValue();
        r0.infos = Internal.copyOf(this.infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
