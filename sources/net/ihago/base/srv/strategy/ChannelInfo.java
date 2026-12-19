package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import biz.CInfo;
import biz.PluginInfo;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ChannelInfo extends AndroidMessage<ChannelInfo, Builder> {
    public static final ProtoAdapter<ChannelInfo> ADAPTER = null;
    public static final Parcelable.Creator<ChannelInfo> CREATOR = null;
    public static final Boolean DEFAULT_IS_RADIO = null;
    public static final Long DEFAULT_ONLINES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 1)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean is_radio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long onlines;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 12)
    public final PluginInfo plugin_info;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<ChannelInfo, Builder> {
        public CInfo cinfo;
        public boolean is_radio;
        public long onlines;
        public PluginInfo plugin_info;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelInfo build() {
            return new ChannelInfo(this.cinfo, Long.valueOf(this.onlines), this.users, this.plugin_info, Boolean.valueOf(this.is_radio), super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder is_radio(Boolean r1) {
            this.is_radio = r1.booleanValue();
            return this;
        }

        public Builder onlines(Long r3) {
            this.onlines = r3.longValue();
            return this;
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelInfo> r0 = ProtoAdapter.newMessageAdapter(ChannelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINES = 0L;
        DEFAULT_IS_RADIO = Boolean.FALSE;
    }

    public ChannelInfo(CInfo r8, Long r9, List<UserInfo> r10, PluginInfo r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ChannelInfo(CInfo r2, Long r3, List<UserInfo> r4, PluginInfo r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cinfo = r2;
        this.onlines = r3;
        this.users = Internal.immutableCopyOf("users", r4);
        this.plugin_info = r5;
        this.is_radio = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelInfo) == true) goto L8;
        return false;
    L8:
        ChannelInfo r6 = (ChannelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L21;
        if (Internal.equals(this.onlines, r6.onlines) == false) goto L21;
        if (this.users.equals(r6.users) == false) goto L21;
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L21;
        if (Internal.equals(this.is_radio, r6.is_radio) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        CInfo r2 = this.cinfo;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.onlines;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.users.hashCode()) * 37;
        PluginInfo r9 = this.plugin_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_radio;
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
        r0.cinfo = this.cinfo;
        r0.onlines = this.onlines.longValue();
        r0.users = Internal.copyOf(this.users);
        r0.plugin_info = this.plugin_info;
        r0.is_radio = this.is_radio.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
