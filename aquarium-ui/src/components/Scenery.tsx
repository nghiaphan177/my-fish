import React from 'react';
import { motion } from 'framer-motion';
import './Scenery.css';

const Scenery: React.FC = () => {
  return (
    <div className="scenery-container">
      {/* Water Surface Waves */}
      <div className="water-surface">
        <svg viewBox="0 0 1440 100" className="wave wave-back" preserveAspectRatio="none">
          <path fill="rgba(255,255,255,0.4)" d="M0,50 C320,100 420,0 740,50 C1060,100 1160,0 1440,50 L1440,100 L0,100 Z"></path>
        </svg>
        <svg viewBox="0 0 1440 100" className="wave wave-front" preserveAspectRatio="none">
          <path fill="rgba(0, 210, 255, 0.6)" d="M0,70 C280,20 450,120 720,70 C990,20 1160,120 1440,70 L1440,100 L0,100 Z"></path>
        </svg>
      </div>
    </div>
  );
};

export default Scenery;
