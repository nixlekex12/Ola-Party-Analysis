package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class CommentConf extends AndroidMessage<CommentConf, Builder> {
    public static final ProtoAdapter<CommentConf> ADAPTER = null;
    public static final Parcelable.Creator<CommentConf> CREATOR = null;
    public static final String DEFAULT_BG_COLOR = "";
    public static final String DEFAULT_GUIDE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> emoji;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String guide;

    public static final class Builder extends Message.Builder<CommentConf, Builder> {
        public String bg_color;
        public List<String> emoji;
        public String guide;

        public Builder() {
            this.emoji = Internal.newMutableList();
        }

        public Builder bg_color(String r1) {
            this.bg_color = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommentConf build() {
            return new CommentConf(this.guide, this.emoji, this.bg_color, super.buildUnknownFields());
        }

        public Builder emoji(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.emoji = r1;
            return this;
        }

        public Builder guide(String r1) {
            this.guide = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CommentConf> r0 = ProtoAdapter.newMessageAdapter(CommentConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CommentConf(String r2, List<String> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CommentConf(String r2, List<String> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.guide = r2;
        this.emoji = Internal.immutableCopyOf("emoji", r3);
        this.bg_color = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommentConf) == true) goto L8;
        return false;
    L8:
        CommentConf r6 = (CommentConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.guide, r6.guide) == false) goto L17;
        if (this.emoji.equals(r6.emoji) == false) goto L17;
        if (Internal.equals(this.bg_color, r6.bg_color) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.guide;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.emoji.hashCode()) * 37;
        String r6 = this.bg_color;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.guide = this.guide;
        r0.emoji = Internal.copyOf(this.emoji);
        r0.bg_color = this.bg_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
