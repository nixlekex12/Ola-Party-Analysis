package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SpinGameMeta extends AndroidMessage<SpinGameMeta, Builder> {
    public static final ProtoAdapter<SpinGameMeta> ADAPTER = null;
    public static final Parcelable.Creator<SpinGameMeta> CREATOR = null;
    public static final String DEFAULT_GAME_EN = "";
    public static final String DEFAULT_GAME_ICON = "";
    public static final Integer DEFAULT_GAME_ID = null;
    public static final String DEFAULT_GAME_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String game_en;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String game_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String game_url;

    public static final class Builder extends Message.Builder<SpinGameMeta, Builder> {
        public String game_en;
        public String game_icon;
        public int game_id;
        public String game_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SpinGameMeta build() {
            return new SpinGameMeta(Integer.valueOf(this.game_id), this.game_en, this.game_icon, this.game_url, super.buildUnknownFields());
        }

        public Builder game_en(String r1) {
            this.game_en = r1;
            return this;
        }

        public Builder game_icon(String r1) {
            this.game_icon = r1;
            return this;
        }

        public Builder game_id(Integer r1) {
            this.game_id = r1.intValue();
            return this;
        }

        public Builder game_url(String r1) {
            this.game_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SpinGameMeta> r0 = ProtoAdapter.newMessageAdapter(SpinGameMeta.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAME_ID = 0;
    }

    public SpinGameMeta(Integer r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SpinGameMeta(Integer r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.game_id = r2;
        this.game_en = r3;
        this.game_icon = r4;
        this.game_url = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SpinGameMeta) == true) goto L8;
        return false;
    L8:
        SpinGameMeta r6 = (SpinGameMeta) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L19;
        if (Internal.equals(this.game_en, r6.game_en) == false) goto L19;
        if (Internal.equals(this.game_icon, r6.game_icon) == false) goto L19;
        if (Internal.equals(this.game_url, r6.game_url) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.game_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.game_en;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.game_icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.game_url;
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
        r0.game_id = this.game_id.intValue();
        r0.game_en = this.game_en;
        r0.game_icon = this.game_icon;
        r0.game_url = this.game_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
