package ikxd.task;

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
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.task.TitleGame#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<TitleGame> game;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long title_id;

    public static final class Builder extends Message.Builder<TitleInfo, Builder> {
        public List<TitleGame> game;
        public long title_id;

        public Builder() {
            this.game = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TitleInfo build() {
            return new TitleInfo(Long.valueOf(this.title_id), this.game, super.buildUnknownFields());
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
    }

    static {
        ProtoAdapter<TitleInfo> r0 = ProtoAdapter.newMessageAdapter(TitleInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TITLE_ID = 0L;
    }

    public TitleInfo(Long r2, List<TitleGame> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public TitleInfo(Long r2, List<TitleGame> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.title_id = r2;
        this.game = Internal.immutableCopyOf("game", r3);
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
    L15:
        return false;
    L11:
        if (Internal.equals(this.title_id, r6.title_id) == false) goto L15;
        if (this.game.equals(r6.game) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.title_id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.game.hashCode();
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
        r0.title_id = this.title_id.longValue();
        r0.game = Internal.copyOf(this.game);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
