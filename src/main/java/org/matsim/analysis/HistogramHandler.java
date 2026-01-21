package org.matsim.analysis;

import java.util.HashMap;
import java.util.Map;

import org.matsim.api.core.v01.Id;
import org.matsim.api.core.v01.events.LinkLeaveEvent;
import org.matsim.api.core.v01.events.handler.LinkLeaveEventHandler;
import org.matsim.api.core.v01.network.Link;

public class HistogramHandler implements LinkLeaveEventHandler {

    public Map<String, Integer> histogram = new HashMap<>();

    // public HistogramHandler(Id targetLinkId) {
    //     this.targetLinkId = targetLinkId;
    // }

    @Override
    public void handleEvent(LinkLeaveEvent linkLeaveEvent) {
        var time = linkLeaveEvent.getTime();
        var key = createKey(time);
        histogram.merge(key, 1, Integer::sum);


        // if (linkLeaveEvent.getLinkId().equals(targetLinkId)) {
        //     int hour = (int) (linkLeaveEvent.getTime() / 3600);
        //     hourlyVolumes.merge(hour, 1, Integer::sum);
        // }        
    }

    private String createKey(double time){
        if (time <11*3600){
            return "10-11";
        } else if (time <12*3600){
            return "11-12";
        } else if (time < 13*3600){
            return "12-13";
        } else if (time < 14*3600){
            return "13-14";
        } else if (time < 15*3600){
            return "14-15";
        } else {
            return "others";
        }
    }

    // @Override
    // public void reset(int iteration) {
    //     hourlyVolumes.clear();
    // }

    // public Map<Integer, Integer> getHourlyVolumes() {
    //     return hourlyVolumes;
    // }

}

// 1256928910007f