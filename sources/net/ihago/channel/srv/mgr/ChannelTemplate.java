package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChannelTemplate extends AndroidMessage<ChannelTemplate, Builder> {
    public static final ProtoAdapter<ChannelTemplate> ADAPTER = null;
    public static final Parcelable.Creator<ChannelTemplate> CREATOR = null;
    public static final String DEFAULT_ABSTRACT_ = "";
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_TEXT1 = "";
    public static final String DEFAULT_TEXT2 = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String abstract_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "net.ihago.channel.srv.mgr.ChannelTemplatePartyInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<ChannelTemplatePartyInfo> party_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String text1;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String text2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String title;

    public static final class Builder extends Message.Builder<ChannelTemplate, Builder> {
        public String abstract_;
        public String icon;
        public String id;
        public List<ChannelTemplatePartyInfo> party_infos;
        public String text1;
        public String text2;
        public String title;

        public Builder() {
            this.party_infos = Internal.newMutableList();
        }

        public Builder abstract_(String r1) {
            this.abstract_ = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelTemplate build() {
            return new ChannelTemplate(this.id, this.icon, this.title, this.abstract_, this.text1, this.text2, this.party_infos, super.buildUnknownFields());
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder party_infos(List<ChannelTemplatePartyInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.party_infos = r1;
            return this;
        }

        public Builder text1(String r1) {
            this.text1 = r1;
            return this;
        }

        public Builder text2(String r1) {
            this.text2 = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelTemplate> r0 = ProtoAdapter.newMessageAdapter(ChannelTemplate.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ChannelTemplate(String r10, String r11, String r12, String r13, String r14, String r15, List<ChannelTemplatePartyInfo> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ChannelTemplate(String r2, String r3, String r4, String r5, String r6, String r7, List<ChannelTemplatePartyInfo> r8, ByteString r9) {
        super(ADAPTER, r9);
        this.id = r2;
        this.icon = r3;
        this.title = r4;
        this.abstract_ = r5;
        this.text1 = r6;
        this.text2 = r7;
        this.party_infos = Internal.immutableCopyOf("party_infos", r8);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelTemplate) == true) goto L8;
        return false;
    L8:
        ChannelTemplate r6 = (ChannelTemplate) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        if (Internal.equals(this.title, r6.title) == false) goto L25;
        if (Internal.equals(this.abstract_, r6.abstract_) == false) goto L25;
        if (Internal.equals(this.text1, r6.text1) == false) goto L25;
        if (Internal.equals(this.text2, r6.text2) == false) goto L25;
        if (this.party_infos.equals(r6.party_infos) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.title;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.abstract_;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.text1;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.text2;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = ((r17 + r3) * 37) + this.party_infos.hashCode();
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
        r0.id = this.id;
        r0.icon = this.icon;
        r0.title = this.title;
        r0.abstract_ = this.abstract_;
        r0.text1 = this.text1;
        r0.text2 = this.text2;
        r0.party_infos = Internal.copyOf(this.party_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
