package net.ihago.im.srv.limited;

import android.os.Parcelable;
import biz.IMMsgSection;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendMsgReq extends AndroidMessage<SendMsgReq, Builder> {
    public static final ProtoAdapter<SendMsgReq> ADAPTER = null;
    public static final Parcelable.Creator<SendMsgReq> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_GROUP_ID = "";
    public static final Integer DEFAULT_GROUP_TYPE = null;
    public static final String DEFAULT_NICK = "";
    public static final String DEFAULT_SEQ_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer group_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String nick;

    @WireField(adapter = "biz.IMMsgSection#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<IMMsgSection> sections;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String seq_id;

    public static final class Builder extends Message.Builder<SendMsgReq, Builder> {
        public String avatar;
        public String group_id;
        public int group_type;
        public String nick;
        public List<IMMsgSection> sections;
        public String seq_id;

        public Builder() {
            this.sections = Internal.newMutableList();
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendMsgReq build() {
            return new SendMsgReq(Integer.valueOf(this.group_type), this.group_id, this.seq_id, this.sections, this.nick, this.avatar, super.buildUnknownFields());
        }

        public Builder group_id(String r1) {
            this.group_id = r1;
            return this;
        }

        public Builder group_type(Integer r1) {
            this.group_type = r1.intValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder sections(List<IMMsgSection> r1) {
            Internal.checkElementsNotNull(r1);
            this.sections = r1;
            return this;
        }

        public Builder seq_id(String r1) {
            this.seq_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendMsgReq> r0 = ProtoAdapter.newMessageAdapter(SendMsgReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GROUP_TYPE = 0;
    }

    public SendMsgReq(Integer r9, String r10, String r11, List<IMMsgSection> r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public SendMsgReq(Integer r2, String r3, String r4, List<IMMsgSection> r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.group_type = r2;
        this.group_id = r3;
        this.seq_id = r4;
        this.sections = Internal.immutableCopyOf("sections", r5);
        this.nick = r6;
        this.avatar = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendMsgReq) == true) goto L8;
        return false;
    L8:
        SendMsgReq r6 = (SendMsgReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.group_type, r6.group_type) == false) goto L23;
        if (Internal.equals(this.group_id, r6.group_id) == false) goto L23;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L23;
        if (this.sections.equals(r6.sections) == false) goto L23;
        if (Internal.equals(this.nick, r6.nick) == false) goto L23;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.group_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.group_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.seq_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.sections.hashCode()) * 37;
        String r12 = this.nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.avatar;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.group_type = this.group_type.intValue();
        r0.group_id = this.group_id;
        r0.seq_id = this.seq_id;
        r0.sections = Internal.copyOf(this.sections);
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
