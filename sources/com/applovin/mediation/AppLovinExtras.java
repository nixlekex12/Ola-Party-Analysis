package com.applovin.mediation;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinExtras {

    public static class Builder {
        private boolean muteAudio;

        public Builder() {
        }

        public Bundle build() {
            Bundle r0 = new Bundle(1);
            r0.putBoolean("mute_audio", this.muteAudio);
            return r0;
        }

        public Builder setMuteAudio(boolean r1) {
            this.muteAudio = r1;
            return this;
        }
    }

    public static class Keys {
        private Keys() {
        }
    }

    public AppLovinExtras() {
    }
}
