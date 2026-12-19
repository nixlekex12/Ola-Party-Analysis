package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TextColor extends AndroidMessage<TextColor, Builder> {
    public static final ProtoAdapter<TextColor> ADAPTER = null;
    public static final Parcelable.Creator<TextColor> CREATOR = null;
    public static final String DEFAULT_CURRENT_WORD_COLOR = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String current_word_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> free_word_colors;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 13)
    public final List<String> privilege_word_colors;

    public static final class Builder extends Message.Builder<TextColor, Builder> {
        public String current_word_color;
        public List<String> free_word_colors;
        public List<String> privilege_word_colors;

        public Builder() {
            this.free_word_colors = Internal.newMutableList();
            this.privilege_word_colors = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TextColor build() {
            return new TextColor(this.current_word_color, this.free_word_colors, this.privilege_word_colors, super.buildUnknownFields());
        }

        public Builder current_word_color(String r1) {
            this.current_word_color = r1;
            return this;
        }

        public Builder free_word_colors(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.free_word_colors = r1;
            return this;
        }

        public Builder privilege_word_colors(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.privilege_word_colors = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TextColor> r0 = ProtoAdapter.newMessageAdapter(TextColor.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public TextColor(String r2, List<String> r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TextColor(String r2, List<String> r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.current_word_color = r2;
        this.free_word_colors = Internal.immutableCopyOf("free_word_colors", r3);
        this.privilege_word_colors = Internal.immutableCopyOf("privilege_word_colors", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TextColor) == true) goto L8;
        return false;
    L8:
        TextColor r6 = (TextColor) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.current_word_color, r6.current_word_color) == false) goto L17;
        if (this.free_word_colors.equals(r6.free_word_colors) == false) goto L17;
        if (this.privilege_word_colors.equals(r6.privilege_word_colors) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.current_word_color;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.free_word_colors.hashCode()) * 37) + this.privilege_word_colors.hashCode();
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
        r0.current_word_color = this.current_word_color;
        r0.free_word_colors = Internal.copyOf(this.free_word_colors);
        r0.privilege_word_colors = Internal.copyOf(this.privilege_word_colors);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
