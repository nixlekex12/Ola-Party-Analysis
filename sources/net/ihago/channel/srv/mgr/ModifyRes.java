package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ModifyRes extends AndroidMessage<ModifyRes, Builder> {
    public static final ProtoAdapter<ModifyRes> ADAPTER = null;
    public static final Parcelable.Creator<ModifyRes> CREATOR = null;
    public static final Long DEFAULT_LABEL_MODIFY_SECS = null;
    public static final String DEFAULT_TAG_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 10)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long label_modify_secs;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String tag_id;

    public static final class Builder extends Message.Builder<ModifyRes, Builder> {
        public CInfo cinfo;
        public long label_modify_secs;
        public Result result;
        public String tag_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ModifyRes build() {
            return new ModifyRes(this.result, this.cinfo, this.tag_id, Long.valueOf(this.label_modify_secs), super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder label_modify_secs(Long r3) {
            this.label_modify_secs = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tag_id(String r1) {
            this.tag_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ModifyRes> r0 = ProtoAdapter.newMessageAdapter(ModifyRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LABEL_MODIFY_SECS = 0L;
    }

    public ModifyRes(Result r7, CInfo r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ModifyRes(Result r2, CInfo r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.cinfo = r3;
        this.tag_id = r4;
        this.label_modify_secs = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ModifyRes) == true) goto L8;
        return false;
    L8:
        ModifyRes r6 = (ModifyRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L19;
        if (Internal.equals(this.tag_id, r6.tag_id) == false) goto L19;
        if (Internal.equals(this.label_modify_secs, r6.label_modify_secs) == false) goto L19;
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
        CInfo r6 = this.cinfo;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.tag_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.label_modify_secs;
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
        r0.result = this.result;
        r0.cinfo = this.cinfo;
        r0.tag_id = this.tag_id;
        r0.label_modify_secs = this.label_modify_secs.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
