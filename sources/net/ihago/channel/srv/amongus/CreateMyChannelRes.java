package net.ihago.channel.srv.amongus;

import android.os.Parcelable;
import biz.CInfo;
import biz.PluginInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CreateMyChannelRes extends AndroidMessage<CreateMyChannelRes, Builder> {
    public static final ProtoAdapter<CreateMyChannelRes> ADAPTER = null;
    public static final Parcelable.Creator<CreateMyChannelRes> CREATOR = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 11)
    public final CInfo cinfo;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 12)
    public final PluginInfo plugin_info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    public static final class Builder extends Message.Builder<CreateMyChannelRes, Builder> {
        public CInfo cinfo;
        public PluginInfo plugin_info;
        public Result result;
        public long sequence;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateMyChannelRes build() {
            return new CreateMyChannelRes(this.result, Long.valueOf(this.sequence), this.cinfo, this.plugin_info, super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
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
    }

    static {
        ProtoAdapter<CreateMyChannelRes> r0 = ProtoAdapter.newMessageAdapter(CreateMyChannelRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
    }

    public CreateMyChannelRes(Result r7, Long r8, CInfo r9, PluginInfo r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public CreateMyChannelRes(Result r2, Long r3, CInfo r4, PluginInfo r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.sequence = r3;
        this.cinfo = r4;
        this.plugin_info = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateMyChannelRes) == true) goto L8;
        return false;
    L8:
        CreateMyChannelRes r6 = (CreateMyChannelRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L19;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L19;
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L19;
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
        CInfo r9 = this.cinfo;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        PluginInfo r12 = this.plugin_info;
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
        r0.sequence = this.sequence.longValue();
        r0.cinfo = this.cinfo;
        r0.plugin_info = this.plugin_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
