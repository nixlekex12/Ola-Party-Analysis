package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomConfChangeNotify extends AndroidMessage<RoomConfChangeNotify, Builder> {
    public static final ProtoAdapter<RoomConfChangeNotify> ADAPTER = null;
    public static final Parcelable.Creator<RoomConfChangeNotify> CREATOR = null;
    public static final Integer DEFAULT_CURRENT_BG_TYPE = null;
    public static final String DEFAULT_NEW_COLOR = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer current_bg_type;

    @WireField(adapter = "net.ihago.room.srv.celebration.CustomizeWordContent#ADAPTER", tag = 13)
    public final CustomizeWordContent customized_word_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String new_color;

    public static final class Builder extends Message.Builder<RoomConfChangeNotify, Builder> {
        public int current_bg_type;
        public CustomizeWordContent customized_word_content;
        public String new_color;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomConfChangeNotify build() {
            return new RoomConfChangeNotify(Integer.valueOf(this.current_bg_type), this.customized_word_content, this.new_color, super.buildUnknownFields());
        }

        public Builder current_bg_type(Integer r1) {
            this.current_bg_type = r1.intValue();
            return this;
        }

        public Builder customized_word_content(CustomizeWordContent r1) {
            this.customized_word_content = r1;
            return this;
        }

        public Builder new_color(String r1) {
            this.new_color = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomConfChangeNotify> r0 = ProtoAdapter.newMessageAdapter(RoomConfChangeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CURRENT_BG_TYPE = 0;
    }

    public RoomConfChangeNotify(Integer r2, CustomizeWordContent r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RoomConfChangeNotify(Integer r2, CustomizeWordContent r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.current_bg_type = r2;
        this.customized_word_content = r3;
        this.new_color = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomConfChangeNotify) == true) goto L8;
        return false;
    L8:
        RoomConfChangeNotify r6 = (RoomConfChangeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.current_bg_type, r6.current_bg_type) == false) goto L17;
        if (Internal.equals(this.customized_word_content, r6.customized_word_content) == false) goto L17;
        if (Internal.equals(this.new_color, r6.new_color) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.current_bg_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CustomizeWordContent r6 = this.customized_word_content;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.new_color;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.current_bg_type = this.current_bg_type.intValue();
        r0.customized_word_content = this.customized_word_content;
        r0.new_color = this.new_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
