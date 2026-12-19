package net.ihago.channel.srv.carousel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ShowStartNotify extends AndroidMessage<ShowStartNotify, Builder> {
    public static final ProtoAdapter<ShowStartNotify> ADAPTER = null;
    public static final Parcelable.Creator<ShowStartNotify> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_CONTENT = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String Content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String Title;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> msg_discard;

    public static final class Builder extends Message.Builder<ShowStartNotify, Builder> {
        public String Content;
        public String Title;
        public String avatar;
        public String cid;
        public Map<String, String> msg_discard;

        public Builder() {
            this.msg_discard = Internal.newMutableMap();
        }

        public Builder Content(String r1) {
            this.Content = r1;
            return this;
        }

        public Builder Title(String r1) {
            this.Title = r1;
            return this;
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
        public ShowStartNotify build() {
            return new ShowStartNotify(this.cid, this.msg_discard, this.avatar, this.Title, this.Content, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder msg_discard(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.msg_discard = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ShowStartNotify> r0 = ProtoAdapter.newMessageAdapter(ShowStartNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ShowStartNotify(String r8, Map<String, String> r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ShowStartNotify(String r2, Map<String, String> r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cid = r2;
        this.msg_discard = Internal.immutableCopyOf("msg_discard", r3);
        this.avatar = r4;
        this.Title = r5;
        this.Content = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShowStartNotify) == true) goto L8;
        return false;
    L8:
        ShowStartNotify r6 = (ShowStartNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (this.msg_discard.equals(r6.msg_discard) == false) goto L21;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L21;
        if (Internal.equals(this.Title, r6.Title) == false) goto L21;
        if (Internal.equals(this.Content, r6.Content) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.msg_discard.hashCode()) * 37;
        String r6 = this.avatar;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.Title;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.Content;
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
        r0.cid = this.cid;
        r0.msg_discard = Internal.copyOf(this.msg_discard);
        r0.avatar = this.avatar;
        r0.Title = this.Title;
        r0.Content = this.Content;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
