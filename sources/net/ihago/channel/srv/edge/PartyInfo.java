package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.channel.srv.mgr.PartyInfoChannel;
import net.ihago.channel.srv.share.ShareStatus;
import net.ihago.room.srv.teamupmatch.ConveneInfo;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PartyInfo extends AndroidMessage<PartyInfo, Builder> {
    public static final ProtoAdapter<PartyInfo> ADAPTER = null;
    public static final Parcelable.Creator<PartyInfo> CREATOR = null;
    public static final String DEFAULT_ICON = "";
    public static final Boolean DEFAULT_IS_FRONT = null;
    public static final Integer DEFAULT_ROLE = null;
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.PartyInfoChannel#ADAPTER", tag = 1)
    public final PartyInfoChannel channel;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.ConveneInfo#ADAPTER", tag = 2)
    public final ConveneInfo convene;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_front;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer role;

    @WireField(adapter = "net.ihago.channel.srv.share.ShareStatus#ADAPTER", tag = 6)
    public final ShareStatus share_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer status;

    public static final class Builder extends Message.Builder<PartyInfo, Builder> {
        public PartyInfoChannel channel;
        public ConveneInfo convene;
        public String icon;
        public boolean is_front;
        public int role;
        public ShareStatus share_status;
        public int status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PartyInfo build() {
            return new PartyInfo(this.channel, this.convene, Boolean.valueOf(this.is_front), Integer.valueOf(this.status), this.icon, this.share_status, Integer.valueOf(this.role), super.buildUnknownFields());
        }

        public Builder channel(PartyInfoChannel r1) {
            this.channel = r1;
            return this;
        }

        public Builder convene(ConveneInfo r1) {
            this.convene = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder is_front(Boolean r1) {
            this.is_front = r1.booleanValue();
            return this;
        }

        public Builder role(Integer r1) {
            this.role = r1.intValue();
            return this;
        }

        public Builder share_status(ShareStatus r1) {
            this.share_status = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PartyInfo> r0 = ProtoAdapter.newMessageAdapter(PartyInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_FRONT = Boolean.FALSE;
        DEFAULT_STATUS = 0;
        DEFAULT_ROLE = 0;
    }

    public PartyInfo(PartyInfoChannel r10, ConveneInfo r11, Boolean r12, Integer r13, String r14, ShareStatus r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public PartyInfo(PartyInfoChannel r2, ConveneInfo r3, Boolean r4, Integer r5, String r6, ShareStatus r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.channel = r2;
        this.convene = r3;
        this.is_front = r4;
        this.status = r5;
        this.icon = r6;
        this.share_status = r7;
        this.role = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PartyInfo) == true) goto L8;
        return false;
    L8:
        PartyInfo r6 = (PartyInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.channel, r6.channel) == false) goto L25;
        if (Internal.equals(this.convene, r6.convene) == false) goto L25;
        if (Internal.equals(this.is_front, r6.is_front) == false) goto L25;
        if (Internal.equals(this.status, r6.status) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        if (Internal.equals(this.share_status, r6.share_status) == false) goto L25;
        if (Internal.equals(this.role, r6.role) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        PartyInfoChannel r2 = this.channel;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ConveneInfo r6 = this.convene;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_front;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.status;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.icon;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ShareStatus r18 = this.share_status;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.role;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.channel = this.channel;
        r0.convene = this.convene;
        r0.is_front = this.is_front.booleanValue();
        r0.status = this.status.intValue();
        r0.icon = this.icon;
        r0.share_status = this.share_status;
        r0.role = this.role.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
