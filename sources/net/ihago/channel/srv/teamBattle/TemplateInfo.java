package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TemplateInfo extends AndroidMessage<TemplateInfo, Builder> {
    public static final ProtoAdapter<TemplateInfo> ADAPTER = null;
    public static final Parcelable.Creator<TemplateInfo> CREATOR = null;
    public static final Boolean DEFAULT_NEEDGUIDE = null;
    public static final Integer DEFAULT_PLAYERCOUNT = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Integer DEFAULT_TEMPLATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean needGuide;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer playerCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer template;

    public static final class Builder extends Message.Builder<TemplateInfo, Builder> {
        public boolean needGuide;
        public int playerCount;
        public int status;
        public int template;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TemplateInfo build() {
            return new TemplateInfo(Integer.valueOf(this.template), Integer.valueOf(this.playerCount), Integer.valueOf(this.status), Boolean.valueOf(this.needGuide), super.buildUnknownFields());
        }

        public Builder needGuide(Boolean r1) {
            this.needGuide = r1.booleanValue();
            return this;
        }

        public Builder playerCount(Integer r1) {
            this.playerCount = r1.intValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder template(Integer r1) {
            this.template = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TemplateInfo> r0 = ProtoAdapter.newMessageAdapter(TemplateInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEMPLATE = 0;
        DEFAULT_PLAYERCOUNT = 0;
        DEFAULT_STATUS = 0;
        DEFAULT_NEEDGUIDE = Boolean.FALSE;
    }

    public TemplateInfo(Integer r7, Integer r8, Integer r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public TemplateInfo(Integer r2, Integer r3, Integer r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.template = r2;
        this.playerCount = r3;
        this.status = r4;
        this.needGuide = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TemplateInfo) == true) goto L8;
        return false;
    L8:
        TemplateInfo r6 = (TemplateInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.template, r6.template) == false) goto L19;
        if (Internal.equals(this.playerCount, r6.playerCount) == false) goto L19;
        if (Internal.equals(this.status, r6.status) == false) goto L19;
        if (Internal.equals(this.needGuide, r6.needGuide) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.template;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.playerCount;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.needGuide;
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
        r0.template = this.template.intValue();
        r0.playerCount = this.playerCount.intValue();
        r0.status = this.status.intValue();
        r0.needGuide = this.needGuide.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
