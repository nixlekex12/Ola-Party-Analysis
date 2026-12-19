package com.tradplus.ads.base.common;

import com.tradplus.ads.base.bean.TPAdMediaInfo;

/* JADX INFO: loaded from: classes4.dex */
public interface TPVideoAdPlayer {

    public interface TPVideoAdPlayerCallback {
        void onAdProgress(TPAdMediaInfo r1, TPVideoProgressUpdate r2);

        void onBuffering(TPAdMediaInfo r1);

        void onContentComplete();

        void onEnded(TPAdMediaInfo r1);

        void onError(TPAdMediaInfo r1);

        void onLoaded(TPAdMediaInfo r1);

        void onPause(TPAdMediaInfo r1);

        void onPlay(TPAdMediaInfo r1);

        void onResume(TPAdMediaInfo r1);

        void onVolumeChanged(TPAdMediaInfo r1, int r2);
    }

    void addCallback(TPVideoAdPlayerCallback r1);

    void loadAd(TPAdMediaInfo r1, Object r2);

    void pauseAd(TPAdMediaInfo r1);

    void playAd(TPAdMediaInfo r1);

    void release();

    void removeCallback(TPVideoAdPlayerCallback r1);

    void stopAd(TPAdMediaInfo r1);
}
