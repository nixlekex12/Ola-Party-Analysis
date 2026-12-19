package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommoditySystemConfig extends AndroidMessage<CommoditySystemConfig, Builder> {
    public static final ProtoAdapter<CommoditySystemConfig> ADAPTER = null;
    public static final Parcelable.Creator<CommoditySystemConfig> CREATOR = null;
    public static final Boolean DEFAULT_DISABLE_SYSTEM_TOOL_ISSUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean disable_system_tool_issue;

    public static final class Builder extends Message.Builder<CommoditySystemConfig, Builder> {
        public boolean disable_system_tool_issue;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommoditySystemConfig build() {
            return new CommoditySystemConfig(Boolean.valueOf(this.disable_system_tool_issue), super.buildUnknownFields());
        }

        public Builder disable_system_tool_issue(Boolean r1) {
            this.disable_system_tool_issue = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CommoditySystemConfig> r0 = ProtoAdapter.newMessageAdapter(CommoditySystemConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DISABLE_SYSTEM_TOOL_ISSUE = Boolean.FALSE;
    }

    public CommoditySystemConfig(Boolean r2) {
        this(r2, ByteString.EMPTY);
    }

    public CommoditySystemConfig(Boolean r2, ByteString r3) {
        super(ADAPTER, r3);
        this.disable_system_tool_issue = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommoditySystemConfig) == true) goto L8;
        return false;
    L8:
        CommoditySystemConfig r6 = (CommoditySystemConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.disable_system_tool_issue, r6.disable_system_tool_issue) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.disable_system_tool_issue;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.disable_system_tool_issue = this.disable_system_tool_issue.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
