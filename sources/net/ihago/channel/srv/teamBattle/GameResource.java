package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameResource extends AndroidMessage<GameResource, Builder> {
    public static final ProtoAdapter<GameResource> ADAPTER = null;
    public static final Parcelable.Creator<GameResource> CREATOR = null;
    public static final String DEFAULT_ROOMID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String roomId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> urls;

    public static final class Builder extends Message.Builder<GameResource, Builder> {
        public String roomId;
        public List<String> urls;

        public Builder() {
            this.urls = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameResource build() {
            return new GameResource(this.roomId, this.urls, super.buildUnknownFields());
        }

        public Builder roomId(String r1) {
            this.roomId = r1;
            return this;
        }

        public Builder urls(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.urls = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameResource> r0 = ProtoAdapter.newMessageAdapter(GameResource.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameResource(String r2, List<String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GameResource(String r2, List<String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.roomId = r2;
        this.urls = Internal.immutableCopyOf("urls", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameResource) == true) goto L8;
        return false;
    L8:
        GameResource r6 = (GameResource) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.roomId, r6.roomId) == false) goto L15;
        if (this.urls.equals(r6.urls) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.roomId;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.urls.hashCode();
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
        r0.roomId = this.roomId;
        r0.urls = Internal.copyOf(this.urls);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
