package ikxd.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TitleInfo extends AndroidMessage<TitleInfo, Builder> {
    public static final ProtoAdapter<TitleInfo> ADAPTER = null;
    public static final Parcelable.Creator<TitleInfo> CREATOR = null;
    public static final Long DEFAULT_TITLE_ID = null;
    public static final String DEFAULT_TITLE_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.uinfo.TitleGame#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<TitleGame> game;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long title_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String title_name;

    public static final class Builder extends Message.Builder<TitleInfo, Builder> {
        public List<TitleGame> game;
        public long title_id;
        public String title_name;

        public Builder() {
            this.game = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TitleInfo build() {
            return new TitleInfo(Long.valueOf(this.title_id), this.title_name, this.game, super.buildUnknownFields());
        }

        public Builder game(List<TitleGame> r1) {
            Internal.checkElementsNotNull(r1);
            this.game = r1;
            return this;
        }

        public Builder title_id(Long r3) {
            this.title_id = r3.longValue();
            return this;
        }

        public Builder title_name(String r1) {
            this.title_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TitleInfo> r0 = ProtoAdapter.newMessageAdapter(TitleInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TITLE_ID = 0L;
    }

    public TitleInfo(Long r2, String r3, List<TitleGame> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TitleInfo(Long r2, String r3, List<TitleGame> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.title_id = r2;
        this.title_name = r3;
        this.game = Internal.immutableCopyOf("game", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TitleInfo) == true) goto L8;
        return false;
    L8:
        TitleInfo r6 = (TitleInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.title_id, r6.title_id) == false) goto L17;
        if (Internal.equals(this.title_name, r6.title_name) == false) goto L17;
        if (this.game.equals(r6.game) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.title_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.title_name;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.game.hashCode();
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
        r0.title_id = this.title_id.longValue();
        r0.title_name = this.title_name;
        r0.game = Internal.copyOf(this.game);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
