package net.ihago.channel.srv.mgr;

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
public final class GetChannelTemplateRes extends AndroidMessage<GetChannelTemplateRes, Builder> {
    public static final ProtoAdapter<GetChannelTemplateRes> ADAPTER = null;
    public static final Parcelable.Creator<GetChannelTemplateRes> CREATOR = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.ChannelTemplate#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<ChannelTemplate> channel_templates;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long version;

    public static final class Builder extends Message.Builder<GetChannelTemplateRes, Builder> {
        public List<ChannelTemplate> channel_templates;
        public Result result;
        public long version;

        public Builder() {
            this.channel_templates = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetChannelTemplateRes build() {
            return new GetChannelTemplateRes(this.result, Long.valueOf(this.version), this.channel_templates, super.buildUnknownFields());
        }

        public Builder channel_templates(List<ChannelTemplate> r1) {
            Internal.checkElementsNotNull(r1);
            this.channel_templates = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetChannelTemplateRes> r0 = ProtoAdapter.newMessageAdapter(GetChannelTemplateRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VERSION = 0L;
    }

    public GetChannelTemplateRes(Result r2, Long r3, List<ChannelTemplate> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetChannelTemplateRes(Result r2, Long r3, List<ChannelTemplate> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.version = r3;
        this.channel_templates = Internal.immutableCopyOf("channel_templates", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetChannelTemplateRes) == true) goto L8;
        return false;
    L8:
        GetChannelTemplateRes r6 = (GetChannelTemplateRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.version, r6.version) == false) goto L17;
        if (this.channel_templates.equals(r6.channel_templates) == false) goto L17;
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
        int r5 = (r1 + r4) * 37;
        Long r6 = this.version;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.channel_templates.hashCode();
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
        r0.version = this.version.longValue();
        r0.channel_templates = Internal.copyOf(this.channel_templates);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
